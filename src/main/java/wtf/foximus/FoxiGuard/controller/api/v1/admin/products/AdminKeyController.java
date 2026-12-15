package wtf.foximus.foxiguard.controller.api.v1.admin.products;

import org.springframework.web.bind.annotation.RequestBody;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import wtf.foximus.foxiguard.dto.GenerateKeysRequest;
import wtf.foximus.foxiguard.service.LicenseKeyService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/keys")
@RequiredArgsConstructor
public class AdminKeyController {

    private final LicenseKeyService licenseKeyService;

    @PostMapping("/generate")
    public ResponseEntity<List<String>> generateKeys(@RequestBody GenerateKeysRequest request){
        List<String> keys = licenseKeyService.generateProductKey(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(keys);
    }

}
