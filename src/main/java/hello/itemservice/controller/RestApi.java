package hello.itemservice.controller;


import hello.itemservice.entity.IntroduceBody;
import hello.itemservice.repository.IntroduceRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class RestApi {

    private final IntroduceRepository introduceRepository;
    
    @GetMapping("/get-introduce-v1")
    public IntroduceBody getIntroduceV1() {

        IntroduceBody introduceBody = new IntroduceBody();
        introduceBody.setDescription("my introduce");

        return introduceBody;
    }

    @GetMapping("get-introduce-v2")
    public Map<String, String> getIntroduceV2() {

        HashMap<String, String> response = new HashMap<>();

        response.put("description", "my introduce");
        return response;
    }


    @GetMapping("/get-introduce-v4")
    public ResponseEntity<Map<String, String>> getIntroduceV4() {

        IntroduceBody introduceBody = new IntroduceBody();
        introduceBody.setDescription("my introduce");

        Map<String, String> response = new HashMap<>();

        response.put("status", "hi");
        response.put("isSucess", "ture");

//        return ResponseEntity.ok(response);

//        return new ResponseEntity<>(response, HttpStatus.OK);
        return ResponseEntity.ok(response);

    }

    @GetMapping("/get-introduce-v5")
    public ResponseEntity<Map<String, Object>> getIntroduceV5() {

        IntroduceBody introduceBody = new IntroduceBody();
        introduceBody.setDescription("my introduce");

        Map<String, Object> response = new HashMap<>();

        response.put("isSucess", "ture");
        response.put("introduceBody",introduceBody);

        return ResponseEntity.ok(response);

    }
    @GetMapping("/get-introduce-v6")
    public ResponseEntity<Map<String, String>> getIntroduceV6() {

        List<IntroduceBody> introduceList = introduceRepository.findAll();

        Map<String, String> response = new HashMap<>();

        if (!introduceList.isEmpty()) {
            IntroduceBody introduceBody = introduceList.get(0);// 예시: 첫 번째 값만 사용
            response.put("status", "true");
            response.put("description", introduceBody.getDescription());
        } else {
            response.put("status", "false");
            response.put("description", "No data found");
        }

        return ResponseEntity.ok(response);

    }



}
