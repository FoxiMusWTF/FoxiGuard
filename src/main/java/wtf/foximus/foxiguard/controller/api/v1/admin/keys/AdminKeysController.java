package wtf.foximus.foxiguard.controller.api.v1.admin.keys;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import wtf.foximus.foxiguard.dto.GenerateKeysRequest;
import wtf.foximus.foxiguard.dto.KeysResponse;
import wtf.foximus.foxiguard.service.LicenseKeysService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/keys")
@RequiredArgsConstructor
public class AdminKeysController {

    private final LicenseKeysService licenseKeysService;

    @PostMapping("/generate")
    public ResponseEntity<List<String>> generateKeys(@RequestBody GenerateKeysRequest request){
        List<String> keys = licenseKeysService.generateProductKeys(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(keys);
    }

    @GetMapping
    public ResponseEntity<List<KeysResponse>> getAllKeys(){
        return ResponseEntity.ok(licenseKeysService.getAllKeys());
    }

}
