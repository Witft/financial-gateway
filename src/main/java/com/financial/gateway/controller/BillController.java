package com.financial.gateway.controller;

import com.financial.gateway.common.BizException;
import com.financial.gateway.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 账单上传测试 Controller
 *
 * 【示例接口，供 AI 编写测试时参考】
 * 实际业务逻辑在模块三完善，这里先用占位实现验证整体链路通畅。
 */
@Slf4j
@RestController
@RequestMapping("/api/bills")
@RequiredArgsConstructor
@Tag(name = "账单管理", description = "账单上传与查询接口")
public class BillController {

    @Operation(summary = "上传账单文件", description = "接收微信/支付宝 CSV 账单，透传 Python 解析，落库 MySQL")
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<Integer> uploadBill(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "source", defaultValue = "WECHAT") String source
    ) {
        // ========== 参数校验 ==========
        if (file == null || file.isEmpty()) {
            throw BizException.badRequest("文件不能为空");
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null ||
            (!originalFilename.toLowerCase().endsWith(".csv"))) {
            throw BizException.badRequest("不支持的文件类型，仅支持 CSV 格式");
        }

        if (file.getSize() > 10 * 1024 * 1024) {
            throw BizException.badRequest("文件大小不能超过 10MB");
        }

        // ========== TODO: 业务逻辑（模块三实现）==========
        // 1. 通过 WebClient 透传文件给 Python /api/parse-bill
        // 2. 解析返回的 transactions
        // 3. 批量落库（UserID 从 JWT Token 中提取）
        // 4. 返回插入数量

        log.info("收到账单上传请求: 文件名={}, 大小={}KB, 来源={}",
                originalFilename, file.getSize() / 1024, source);

        // 占位返回，实际返回插入的记录数
        return Result.success("账单上传成功（测试数据）", 0);
    }
}
