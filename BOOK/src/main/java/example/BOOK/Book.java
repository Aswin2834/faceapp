package example.BOOK;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book 
{
	private int bookid;
	private String bookName;
	private int bookprice;
}
