package com.cpan228.World.Cup.Event.Hub.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Team {

  @Id
  private Long id;
  private String name;
  @Column(name = "group_name")
  private String group;
  private String confederation;

  @Column(name = "team_rank")
  private int rank;
  @Column(name = "flag_url")
  private String flagUrl;

public Team(long id, String name, String group, String confederation, int rank, String flagUrl) {
    this.id = id;
    this.name = name;
    this.group = group;
    this.confederation = confederation;
    this.rank = rank;
    this.flagUrl = flagUrl;
}

}
