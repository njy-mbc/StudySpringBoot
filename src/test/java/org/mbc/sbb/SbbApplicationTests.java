package org.mbc.sbb;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@SpringBootTest
class SbbApplicationTests {

    @Autowired
    private QuestionRepository qr;

	@Test
	void contextLoads() {
	}

    /*
    @Test   // JUnit 실행시 Test 어노테이션만 실행
    void testJpa(){
        Question q1 = new Question();
        q1.setSubject("sbb가 무엇인가요?");
        q1.setContent("sbb에 대해 알고 싶습니다");
        q1.setCreateDate(LocalDateTime.now());
        this.qr.save(q1);

        Question q2 = new Question();
        q2.setSubject("스프링부트 모델 질문입니다.");
        q2.setContent("id는 자동으로 생성되나요?");
        q2.setCreateDate(LocalDateTime.now());
        this.qr.save(q2);
    }
    */

    @Test
    void testJpa(){
        List<Question> questions = this.qr.findAll();
        assertEquals(2, questions.size());

        Question q = questions.get(0);
        assertEquals("sbb가 무엇인가요?", q.getSubject());
    }

    @Test
    void testFindById(){
        Optional<Question> oq = this.qr.findById(1);    // 조건부로 반환(null값)되기 때문에 Optional 클래스로 받음

        if(oq.isPresent()){
            Question q = oq.get();
            assertEquals("sbb가 무엇인가요?", q.getSubject());
        }
    }

    @Test
    void testFindBySubject(){
        Question q = this.qr.findBySubject("sbb가 무엇인가요?");
        assertEquals(1, q.getId());
    }

    @Test
    void testFindBySubjectAndContent(){
        Optional<Question> oq = this.qr.findBySubjectAndContent("sbb가 무엇인가요?", "sbb에 대해 알고 싶습니다");

        if(oq.isPresent()) {
            Question q = oq.get();
            assertEquals(1, q.getId());
        }
    }

    @Test
    void findBySubjectLike(){
        Optional<List<Question>> oql = this.qr.findBySubjectLike("sbb%");

        if(oql.isPresent()){
            List<Question> ql = oql.get();
            assertEquals(1, ql.size());
        }
    }
}
