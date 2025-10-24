package com.ruoyi.web.controller.ai;

import io.github.briqt.spark4j.SparkClient;
import io.github.briqt.spark4j.constant.SparkApiVersion;
import io.github.briqt.spark4j.model.SparkMessage;
import io.github.briqt.spark4j.model.SparkSyncChatResponse;
import io.github.briqt.spark4j.model.request.SparkRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
public class SparkManager {
    @Resource
    private SparkClient sparkClient;

    /**
     * AI生成问题的预设条件
     */
    public static final String PRECONDITION ="根据我以下描述的身体状况，帮我分析需要使用什么中药方剂，然后这个方剂里面有什么药材\n" +
            "\n我需要你生成的信息只有，1。推荐的方剂只有一种就可以，2。方剂针对的症状，3。方剂对应的中药材不要使用圆点这些符号，只需要  正文内容\n" +
            "\n 指定格式返回的格式 。药剂名称: xxxx  药剂功能: xxxx 注意事项:xxx 初期症状表现:xxx 中期症状表现:xxx 后期症状表现:xxx  药剂需要的药材:xxxx 一定要按我规定的格式返回数据，不需要有任何多余的内容出现,药剂需要的药材只需要药材的名称。";


    public static final String PRECONDITION_QUESTION="根据我下述内容，以中医的角度分析身体情况。必须按我下面说的格式回答问题。" +
            "体质:xxx 体质特征:xxx   养生建议:xxxx  饮食调理:xxxx  运动方式:xxxxx 生活习惯调整:xxxx   不要有过多的废话，内容要简介干净整齐";


    /**
     * 向星火AI发送请求
     *
     * @param content
     * @return
     */
    public String sendMesToAIUseXingHuo(final String content) {
        // 消息列表，可以在此列表添加历史对话记录
        List<SparkMessage> messages = new ArrayList<>();
        messages.add(SparkMessage.systemContent(PRECONDITION));
        messages.add(SparkMessage.userContent(content));
        // 构造请求
        SparkRequest sparkRequest = SparkRequest.builder()
                // 消息列表
                .messages(messages)
                // 模型回答的tokens的最大长度，非必传，默认为2048
                .maxTokens(2048)
                // 结果随机性，取值越高随机性越强，即相同的问题得到的不同答案的可能性越高，非必传，取值为[0,1]，默认为0.5
                .temperature(0.2)
                // 指定请求版本
                .apiVersion(SparkApiVersion.V3_5)
                .build();
        // 同步调用
        SparkSyncChatResponse chatResponse = sparkClient.chatSync(sparkRequest);
        String responseContent = chatResponse.getContent();
        log.info("星火AI返回的结果{}", responseContent);
        return responseContent;
    }

    public String sendMesToAIUseXingHuoQuestion(String param) {
        // 消息列表，可以在此列表添加历史对话记录
        List<SparkMessage> messages = new ArrayList<>();
        messages.add(SparkMessage.systemContent(PRECONDITION_QUESTION));
        messages.add(SparkMessage.userContent(param));
        // 构造请求
        SparkRequest sparkRequest = SparkRequest.builder()
                // 消息列表
                .messages(messages)
                // 模型回答的tokens的最大长度，非必传，默认为2048
                .maxTokens(2048)
                // 结果随机性，取值越高随机性越强，即相同的问题得到的不同答案的可能性越高，非必传，取值为[0,1]，默认为0.5
                .temperature(0.2)
                // 指定请求版本
                .apiVersion(SparkApiVersion.V3_5)
                .build();
        // 同步调用
        SparkSyncChatResponse chatResponse = sparkClient.chatSync(sparkRequest);
        String responseContent = chatResponse.getContent();
        log.info("星火AI返回的结果{}", responseContent);
        return responseContent;
    }
}

