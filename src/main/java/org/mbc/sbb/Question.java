package org.mbc.sbb;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ToString
@Entity
public class Question {
    @Id // 기본키 지정 애너테이션
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AutoIncrement 지정, IDENTITY(고유번호)
    private Integer id;

    @Column(length = 200)   // VARCHAR, 길이제한 : 200
    private String subject;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime createDate;

    @OneToMany(mappedBy = "question", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    private List<Answer> answerList;
}
