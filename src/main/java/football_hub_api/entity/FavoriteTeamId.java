package football_hub_api.entity;

import lombok.Getter;
import lombok.Setter;
import java.io.Serializable;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import jakarta.persistence.Entity;
import jakarta.persistence.Embeddable;

@Entity
@Embeddable
@Getter @Setter
@NoArgsConstructor
@EqualsAndHashCode
public class FavoriteTeamId implements Serializable {

    private Long userId;
    private Long competitionId;

}
