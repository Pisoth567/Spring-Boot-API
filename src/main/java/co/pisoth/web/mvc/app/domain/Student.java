package co.pisoth.web.mvc.app.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private String uuid;
    private Integer id;
    private String name;
    private String phone;
    private String address;
    private String grade;
}