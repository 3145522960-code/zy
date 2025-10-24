package com.ruoyi.system.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.ruoyi.system.domain.ConstitutionEvaluation;
import com.ruoyi.system.mapper.ConstitutionEvaluationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.EvaluationQuestionMapper;
import com.ruoyi.system.domain.EvaluationQuestion;
import com.ruoyi.system.service.IEvaluationQuestionService;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

/**
 * 测评问卷问题Service业务层处理
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class EvaluationQuestionServiceImpl implements IEvaluationQuestionService
{
    @Autowired
    private EvaluationQuestionMapper evaluationQuestionMapper;
    @Autowired
    private RestTemplate restTemplate;

    @Resource
    private ConstitutionEvaluationMapper constitutionEvaluationMapper;
    /**
     * 查询测评问卷问题
     *
     * @param id 测评问卷问题主键
     * @return 测评问卷问题
     */
    @Override
    public EvaluationQuestion selectEvaluationQuestionById(Integer id)
    {
        return evaluationQuestionMapper.selectEvaluationQuestionById(id);
    }

    /**
     * 查询测评问卷问题列表
     *
     * @param evaluationQuestion 测评问卷问题
     * @return 测评问卷问题
     */
    @Override
    public List<EvaluationQuestion> selectEvaluationQuestionList(EvaluationQuestion evaluationQuestion)
    {
        return evaluationQuestionMapper.selectEvaluationQuestionList(evaluationQuestion);
    }

    /**
     * 新增测评问卷问题
     *
     * @param evaluationQuestion 测评问卷问题
     * @return 结果
     */
    @Override
    public int insertEvaluationQuestion(EvaluationQuestion evaluationQuestion)
    {
        return evaluationQuestionMapper.insertEvaluationQuestion(evaluationQuestion);
    }

    /**
     * 修改测评问卷问题
     *
     * @param evaluationQuestion 测评问卷问题
     * @return 结果
     */
    @Override
    public int updateEvaluationQuestion(EvaluationQuestion evaluationQuestion)
    {
        return evaluationQuestionMapper.updateEvaluationQuestion(evaluationQuestion);
    }

    /**
     * 批量删除测评问卷问题
     *
     * @param ids 需要删除的测评问卷问题主键
     * @return 结果
     */
    @Override
    public int deleteEvaluationQuestionByIds(Integer[] ids)
    {
        return evaluationQuestionMapper.deleteEvaluationQuestionByIds(ids);
    }

    /**
     * 删除测评问卷问题信息
     *
     * @param id 测评问卷问题主键
     * @return 结果
     */
    @Override
    public int deleteEvaluationQuestionById(Integer id)
    {
        return evaluationQuestionMapper.deleteEvaluationQuestionById(id);
    }

    @Override
    public String generateCharacter(String answer,String userId, String token) {
        String url = "http://localhost/dev-api/ai/generateTizhi?param="+answer;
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
        System.out.println("======");
        System.out.println(body);
        System.out.println("======");
        System.out.println("1111111");

        // 提取并打印各个字段
        String result = extractField(body, "体质");
        String recommendation = extractField(body, "养生建议");
        String description = extractField(body, "体质特征");
        String dietSuggestion = extractField(body, "饮食调理");

        String sport = extractField(body, "运动方式");

        String life= extractField(body, "生活习惯调整");



        ConstitutionEvaluation constitutionEvaluation = new ConstitutionEvaluation();
        //体质类型
        constitutionEvaluation.setResult(result);
        //养生建议
        constitutionEvaluation.setRecommendation(recommendation);
        //体质特征
        constitutionEvaluation.setDescription(description);
        //饮食建议
        constitutionEvaluation.setDietSuggestion(dietSuggestion);
        //运动建议
        constitutionEvaluation.setExerciseSuggestion(sport);
        //生活习惯建议
        constitutionEvaluation.setLifestyleSuggestion(life);

        constitutionEvaluation.setUserId(Integer.valueOf(userId));

        // 获取当前日期和时间
        LocalDateTime now = LocalDateTime.now();
        // 定义日期格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // 格式化当前日期和时间
        String formattedDate = now.format(formatter);
        constitutionEvaluation.setEvaluationDate(formattedDate);
        //插入到数据库中

        constitutionEvaluationMapper.insertConstitutionEvaluation(constitutionEvaluation);




        return  body;
    }



    public static String extractField(String text, String fieldName) {
        Pattern pattern = Pattern.compile(fieldName + "\\s*[：:]\\s*(.*?)(?=\\n|$)");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group(1).trim();
        }
        return "";
    }
}
