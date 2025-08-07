package in.sal.rest.restful_web_services.user;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Component;

@Component
public class UserDaoService 
{
	//JPA/Hibernate> Database
	//UserDaoService > Static List
	
	private static List<User> users=new ArrayList<>();
	
	private static Integer count=0;
	
	static {
		
		users.add(new User(++count,"Sandip",LocalDate.now().minusYears(25)));
		users.add(new User(++count,"ABC",LocalDate.now().minusYears(30)));
		users.add(new User(++count,"XYZ6",LocalDate.now().minusYears(35)));
	}
	
	public List<User> findAll()
	{
		return users;
	}
	public User findOne(int id) throws Exception
	{
//		for(User user:users)
//		{
//			if(user.getId().equals(id))
//			{
//				return user;
//			}
//			else
//			{
//				throw new Exception("Id not matched "+id);
//				
//			}
//		}
//		return null;
		
		Predicate<? super User> perdicate=user-> user.getId().equals(id);
		return users.stream().filter(perdicate).findFirst().orElse(null);
	}
	
	public User save(User user)
	{
		user.setId(++count);
		users.add(user);
		return user;
	}
	
	public void delete(int id)
	{
		Predicate<? super User> predicate=user->user.getId().equals(id);
		users.removeIf(predicate);
	}
	
//	public User delete(int id)
//	{
//		Iterator<User> iterator=users.iterator();
//		
//		if(iterator.hasNext())
//		{
//			iterator.remove();
//			return 
//		}
//	}
	public User update(User user)
	{
		users.add(user);
		return user;
	}
}
