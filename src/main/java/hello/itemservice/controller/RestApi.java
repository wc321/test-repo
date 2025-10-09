package hello.itemservice.controller;


import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.HandlerMapping;

import java.util.HashMap;
import java.util.Map;

@RestController
public class RestApi {

    private final HandlerMapping resourceHandlerMapping;

    public RestApi(@Qualifier("resourceHandlerMapping") HandlerMapping resourceHandlerMapping) {
        this.resourceHandlerMapping = resourceHandlerMapping;
    }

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

        IntroduceBody introduceBody = new IntroduceBody();
        introduceBody.setDescription("my introduce");

        Map<String, String> response = new HashMap<>();

        response.put("isSucess", "ture");

        return ResponseEntity.ok(response);

    }

    @Setter
    @Getter
    static class IntroduceBody {

        private String description;

    }



}
