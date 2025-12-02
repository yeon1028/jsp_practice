package repository;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Comment;
import orm.DatabaseBuilder;

public class CommentDAOImpl implements CommentDAO {
	
	private static final Logger log = LoggerFactory.getLogger(CommentDAOImpl.class);
	
	private SqlSession sql;
	
	public CommentDAOImpl() {
		new DatabaseBuilder();
		sql = DatabaseBuilder.getFactory().openSession();
	}

	@Override
	public int insert(Comment c) {
		// insert, update, delete => DB 자체가 변동되는 것이기 때문에 commit 필요
		int isOk = sql.insert("commentMapper.add", c);
		if(isOk > 0) sql.commit();
		return isOk;
	}

	@Override
	public List<Comment> getList(int bno) {
		// TODO Auto-generated method stub
		return sql.selectList("commentMapper.list", bno);
	}

	@Override
	public int delete(int cno) {
		// TODO Auto-generated method stub
		int isOk = sql.delete("commentMapper.del", cno);
		if(isOk > 0) sql.commit();
		return isOk;
	}

	@Override
	public int update(Comment c) {
		// TODO Auto-generated method stub
		int isOk = sql.update("commentMapper.up", c);
		if(isOk > 0) sql.commit();
		return isOk;
	}

}
