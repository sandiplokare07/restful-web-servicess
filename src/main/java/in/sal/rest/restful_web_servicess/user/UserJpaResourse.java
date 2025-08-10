package in.sal.rest.restful_web_servicess.user;

import java.net.URI;
import java.util.List;
import java.util.Optional;

//import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
//
//import org.springframework.hateoas.EntityModel;
//import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import in.sal.rest.restful_web_servicess.jpa.PostRepository;
import in.sal.rest.restful_web_servicess.jpa.UserRepository;
import jakarta.validation.Valid;

@RestController
public class UserJpaResourse
{
	private UserDaoService service;
	
	private UserRepository repository;
	
	private PostRepository postRepository;

	public UserJpaResourse(UserDaoService service,UserRepository repository,
				PostRepository postRepository) {
		super();
		this.service = service;
		this.repository=repository;
		this.postRepository=postRepository;
	}
	
	@GetMapping("/jpa/users")
	public List<User> retrieveAllUsers()
	{
		return repository.findAll();
		
	}
	@GetMapping("/jpa/users/{id}")
	public User retrieveUser(@PathVariable int id) throws Exception
	{
		Optional<User> user = repository.findById(id);
		if(user==null)
		{
			throw new UserNotFoundException("id: "+id);
		}
		
		
		return user.get();
	}
//	@GetMapping("/users/{id}")
//	public EntityModel<User> retrieveUser(@PathVariable int id) throws Exception
//	{
//		User user = service.findOne(id);
//		if(user==null)
//		{
//			throw new UserNotFoundException("id: "+id);
//		}
//		EntityModel<User> entityModel=EntityModel.of(user);
//		WebMvcLinkBuilder link= linkTo(methodOn(this.getClass()).retrieveAllUsers());
//		entityModel.add(link.withRel("all-users")); 
//		
//		return entityModel;
//	}
	@PostMapping("/jpa/users")
	public ResponseEntity<User> createUser(@Valid @RequestBody User user)
	{
		User savedUser = repository.save(user);
		
		URI location= ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(savedUser.getId()).toUri();
		return ResponseEntity.created(location).build();
	}
	@DeleteMapping("/jpa/users/{id}")
	public void deleteUser(@PathVariable int id)
	{
		repository.deleteById(id);
	}
	
	@GetMapping("/jpa/users/{id}/posts")
	public List<Post> retrievePostForUser(@PathVariable int id)
	{
		Optional<User> user = repository.findById(id);
		if(user==null)
		{
			throw new UserNotFoundException("id: "+id);
		}
		
		
		return user.get().getPosts();
	}
	@PostMapping("/jpa/users/{id}/posts")
	public List<Post> createPostForUser(@PathVariable int id,@Valid @RequestBody Post post)
	{
		Optional<User> user = repository.findById(id);
		if(user==null)
		{
			throw new UserNotFoundException("id: "+id);
		}
		
		post.setUser(user.get());
		postRepository.save(post);
		
		return user.get().getPosts();
	}
	@PutMapping("/jpa/users/{id}")
	public User updateUser(@PathVariable int id, @RequestBody User user)
	{
		user.setId(id);
		return repository.save(user);
	}
	
	
}
