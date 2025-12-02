package repository;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Board;
import domain.PagingVO;
import orm.DatabaseBuilder;

public class BoardDAOImpl implements BoardDAO {
	
	// 로그객체
	private static final Logger log = LoggerFactory.getLogger(BoardDAOImpl.class);
	private SqlSession sql;
	
	public BoardDAOImpl() {
		new DatabaseBuilder();
		sql = DatabaseBuilder.getFactory().openSession();
	}

	@Override
	public int insert(Board b) {
		// sql.메서드(namespace.id, object);
		// sql에서 제공하는 메서드는 select, insert, update, delete 와 같이 존재
		log.info("BoardDAOImpl Test...");
		int isOk = sql.insert("boardMapper.add", b);
		
		// commit => insert, update, delete DB 자체의 값이 변경되는 구문
		// 반드시 commit을 해주어야 반영이 됨 => transactionManager 자체 운영
		
		if(isOk > 0) sql.commit();
		
		return isOk;
	}

	@Override
	public List<Board> getList() {
		// TODO Auto-generated method stub
		List<Board> list = sql.selectList("boardMapper.list");
		return list;
	}

	@Override
	public Board getDetail(int bno) {
		// TODO Auto-generated method stub
		return sql.selectOne("boardMapper.detail", bno);
	}

	@Override
	public int update(Board b) {
		// TODO Auto-generated method stub
		// commit => insert, update, delete DB 자체의 값이 변경되는 구문
		// 반드시 commit을 해주어야 반영이 됨 => transactionManager 자체 운영
		int isOk = sql.update("boardMapper.update", b);
		if(isOk > 0) sql.commit();
		return isOk;
	}

	@Override
	public int delete(int bno) {
		// TODO Auto-generated method stub
		int isOk = sql.delete("boardMapper.del", bno);
		if(isOk > 0) sql.commit();
		return isOk;
	}

	@Override
	public List<Board> getPageList(PagingVO pgvo) {
		// TODO Auto-generated method stub
		return sql.selectList("boardMapper.list", pgvo);
	}

	@Override
	public int getTotal(PagingVO pgvo) {
		// TODO Auto-generated method stub
		return sql.selectOne("boardMapper.cnt", pgvo);
	}

}
