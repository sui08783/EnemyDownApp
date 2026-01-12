package plugin.enemydown.app.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import plugin.enemydown.app.mapper.date.GameConfig;
import plugin.enemydown.app.mapper.date.PlayerScore;

@Mapper
public interface PlayerScoreMapper {
  @Select("select * from player_score order by  id asc")
  List<PlayerScore> selectPlayerScoreList();
}
