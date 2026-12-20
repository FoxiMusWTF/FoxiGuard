package wtf.foximus.foxiguard.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import wtf.foximus.foxiguard.dto.GenerateKeysRequest;
import wtf.foximus.foxiguard.dto.KeysResponse;
import wtf.foximus.foxiguard.model.LicenseKey;
import wtf.foximus.foxiguard.model.Product;
import wtf.foximus.foxiguard.repository.LicenseKeyRepository;
import wtf.foximus.foxiguard.repository.ProductRepository;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LicenseKeysService {

    private final LicenseKeyRepository licenseKeyRepository;
    private final ProductRepository productRepository;

    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom random = new SecureRandom();

    private String buildStringKey(String sponsor, String product){
        String suffix = String.format("%s-%s-%s", randomString(5), randomString(5), randomString(5));

        if (sponsor != null && !sponsor.isBlank()){
            return String.format("%s-%s-%s",product, sponsor, suffix);
        }
            return String.format("%s-%s",product, suffix);
        }

    public List<String> generateProductKeys(GenerateKeysRequest request){
        if(request.getCount() <= 0 || request.getCount() > 100){
            throw new IllegalArgumentException("Количество ключей должно быть от 1 до 100");
        } else if (request.getDurationDays() < 1 || request.getDurationDays() > 365){
            throw new IllegalArgumentException("Количество дней должно быть от 1 до 365");
        }
        List<LicenseKey> saveDB = new ArrayList<>();
        List<String> generateKeys = new ArrayList<>();

        String sponsor = request.getSponsor();
        if (sponsor !=null && !sponsor.isBlank()){
            sponsor = sponsor.toUpperCase();
        }else{
            throw new IllegalArgumentException("Sponsor не должен быть null");
        }
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("Продукт не найден"));

        for(int i = 0; i < request.getCount(); i++){
            String code = buildStringKey(sponsor, product.getName().toUpperCase());

            LicenseKey licenseKey = new LicenseKey();
            licenseKey.setKeyValue(code);
            licenseKey.setDurationDays(request.getDurationDays());
            licenseKey.setProduct(product);

            saveDB.add(licenseKey);
            generateKeys.add(code);
        }

        licenseKeyRepository.saveAll(saveDB);
        return generateKeys;
    }

    public List<KeysResponse> getAllKeys(){

        List<KeysResponse> responses = licenseKeyRepository.findAll().stream()
                .map(keys -> {
                    KeysResponse response = new KeysResponse();
                    response.setId(keys.getId());
                    response.setKeyValue(keys.getKeyValue());
                    response.setProductName(keys.getProduct().getName());
                    response.setDurationDays(keys.getDurationDays());
                    response.setUsed(keys.isUsed());
                    response.setCreatedAt(keys.getCreatedAt());
                    if (keys.getActivatedBy() != null){
                        response.setActivatedByUsername(keys.getActivatedBy().getUsername());
                    }
                    return response;
                })
                .toList();
        return responses;
    }

    private static String randomString(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(CHARS.charAt(random.nextInt(CHARS.length())));
        }
        return sb.toString();
    }

}
