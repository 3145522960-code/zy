package com.ruoyi.system.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.domain.MetairlVo;
import com.ruoyi.system.domain.SymptomDiagnosis;
import com.ruoyi.system.mapper.SymptomDiagnosisMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SelfDiagnosisMapper;
import com.ruoyi.system.domain.SelfDiagnosis;
import com.ruoyi.system.service.ISelfDiagnosisService;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

/**
 * 自诊（Self Diagnosis）Service业务层处理
 *
 * @author ruoyi
 * @date 2024-11-05
 */
@Service
public class SelfDiagnosisServiceImpl implements ISelfDiagnosisService
{
    @Autowired
    private SelfDiagnosisMapper selfDiagnosisMapper;
    @Autowired
    private RestTemplate restTemplate;
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private SymptomDiagnosisMapper diagnosisMapper;
    /**
     * 查询自诊（Self Diagnosis）
     *
     * @param id 自诊（Self Diagnosis）主键
     * @return 自诊（Self Diagnosis）
     */
    @Override
    public SelfDiagnosis selectSelfDiagnosisById(Integer id)
    {
        return selfDiagnosisMapper.selectSelfDiagnosisById(id);
    }

    /**
     * 查询自诊（Self Diagnosis）列表
     *
     * @param selfDiagnosis 自诊（Self Diagnosis）
     * @return 自诊（Self Diagnosis）
     */
    @Override
    public List<SelfDiagnosis> selectSelfDiagnosisList(SelfDiagnosis selfDiagnosis)
    {
        return selfDiagnosisMapper.selectSelfDiagnosisList(selfDiagnosis);
    }

    /**
     * 新增自诊（Self Diagnosis）
     *
     * @param selfDiagnosis 自诊（Self Diagnosis）
     * @return 结果
     */
    @Override
    public int insertSelfDiagnosis(SelfDiagnosis selfDiagnosis)
    {
        return selfDiagnosisMapper.insertSelfDiagnosis(selfDiagnosis);
    }

    /**
     * 修改自诊（Self Diagnosis）
     *
     * @param selfDiagnosis 自诊（Self Diagnosis）
     * @return 结果
     */
    @Override
    public int updateSelfDiagnosis(SelfDiagnosis selfDiagnosis)
    {
        return selfDiagnosisMapper.updateSelfDiagnosis(selfDiagnosis);
    }

    /**
     * 批量删除自诊（Self Diagnosis）
     *
     * @param ids 需要删除的自诊（Self Diagnosis）主键
     * @return 结果
     */
    @Override
    public int deleteSelfDiagnosisByIds(Integer[] ids)
    {
        return selfDiagnosisMapper.deleteSelfDiagnosisByIds(ids);
    }

    /**
     * 删除自诊（Self Diagnosis）信息
     *
     * @param id 自诊（Self Diagnosis）主键
     * @return 结果
     */
    @Override
    public int deleteSelfDiagnosisById(Integer id)
    {
        return selfDiagnosisMapper.deleteSelfDiagnosisById(id);
    }
    /**
     * 根据症状调用ai接口生成药方
     */
    @Override
    public MetairlVo generateCharacter(String text,String userId, String token) {
        String url = "http://localhost/dev-api/ai/generate?param="+text;
        System.out.println("url="+url);
        System.out.println("token="+token);
        // 设置请求头，带上token
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);  // 也可以使用其他方式带token，比如自定义header
//        headers.set("Authorization", "Bearer eyJhbGciOiJIUzUxMiJ9.eyJsb2dpbl91c2VyX2tleSI6IjU4NDU0OThkLWI4NjctNDNkZi05ZjUwLTRjNWE3NGNjNGRiYSJ9.lLjGjY7kxGKxgdmiRXdEiJQSaD3pAv3OXMau7z3rudunRoy6ehJaLcjGJLokyJyozxgUOpyPpFnLKYn_QYLPuA");  // 也可以使用其他方式带token，比如自定义header
        HttpEntity<String> entity = new HttpEntity<>(headers);
// 发起GET请求
        ResponseEntity<String> response =
                restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
        String body = response.getBody();
        System.out.println("=====");
        System.out.println(body);
        System.out.println("=====");


        // 提取药剂名称
        String formulaName = extractField(body, "药剂名称");
        System.out.println("药剂名称: " + formulaName);

        // 提取药剂功能
        String formulaFunction = extractField(body, "药剂功能");
        System.out.println("药剂功能: " + formulaFunction);

        // 提取药材列表
        List<String> ingredients = extractIngredients(body);
        System.out.println("药剂需要的药材: " + ingredients);
        //提取初期症状
        String start = extractField(body, "初期症状表现");
        System.out.println("初期症状表现:"+start);
        String mid = extractField(body, "中期症状表现");
        System.out.println("中期症状表现:"+mid);

        String end = extractField(body, "后期症状表现");
        System.out.println("后期症状表现:"+end);

        MetairlVo metairlVo = new MetairlVo();
        metairlVo.setName(formulaName);
        metairlVo.setDescrption(formulaFunction);
        metairlVo.setMetarilList(ingredients);
        metairlVo.setMid(mid);
        metairlVo.setStart(start);
        metairlVo.setEnd(end);

        //将结果插入到数据库中
        SymptomDiagnosis symptomDiagnosis = new SymptomDiagnosis();
        symptomDiagnosis.setDescription(text);
        symptomDiagnosis.setRecommendation(formulaName);
        //药剂功效
        symptomDiagnosis.setCauseAnalysis(formulaFunction);
        //自诊人的昵称
        SysUser user = sysUserMapper.selectUserById(Long.valueOf(userId));
        symptomDiagnosis.setName(user.getNickName());
        diagnosisMapper.insertSymptomDiagnosis(symptomDiagnosis);




        return metairlVo;
    }

    // 提取指定字段的方法
    public static String extractField(String text, String fieldName) {
        Pattern pattern = Pattern.compile(fieldName + "\\s*[：:]\\s*(.*?)(?=\\n|$)");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group(1).trim();
        }
        return "";
    }

    // 提取药材列表的方法
    public static List<String> extractIngredients(String text) {
        List<String> ingredients = new ArrayList<>();
        // 匹配药材部分，考虑中英文符号的不同，以及药材组成和药剂需要的药材
        Pattern pattern = Pattern.compile("(药材组成|药剂需要的药材)\\s*[：:；]\\s*(.*?)(等|。|$)");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            // 提取药材部分并去除“等”字及最后的句号或空格
            String ingredientText = matcher.group(2).replaceAll("等$", "").trim();
            // 将药材分隔符按“、”、“，”进行分割
            String[] parts = ingredientText.split("[、,，]");
            for (String part : parts) {
                if (!part.trim().isEmpty()) {  // 排除空字符串
                    ingredients.add(part.trim());
                }
            }
        }
        return ingredients;
    }
}
