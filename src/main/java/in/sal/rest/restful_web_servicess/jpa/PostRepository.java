package in.sal.rest.restful_web_servicess.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sal.rest.restful_web_servicess.user.Post;

public interface PostRepository extends JpaRepository<Post, Integer>{

}
