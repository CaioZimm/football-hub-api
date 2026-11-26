package football_hub_api.entity;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "favorite_teams")
@Getter @Setter
@NoArgsConstructor
public class FavoriteTeam {

    @EmbeddedId
    private FavoriteTeamId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("user_id")
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("team_id")
    @JoinColumn(name = "team_id")
    private Team team;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public FavoriteTeam(User user, Team team) {
        this.user = user;
        this.team = team;
        this.id = new FavoriteTeamId(/*user.getId(), team.getId()*/);
    }
}
