package dev.prakash.Splitwise_Jan26.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
/*
  JPA listens to every DB event. DB notifies JPA whenever any change occurs in a table.
  Now, in application if we want to leverage this event, then we need to hook(meaning register our class to JPA for as Event Listeners)
  We register by to JPA by @EventListeners(AuditingEventListener.class)

  For our BaseModel case we don't need above JPA handling annotations as we ony want to update/create timestamp. So,
  @CreatedDate -> AuditingEventListener.class has callbacks which look like @Pre... @Post.. etc where,
                  methods automatically fills the TIMESTAMP when a row was created
  @LastModifiedDate -> AuditingEventListener.class has callbacks which look like @Pre... @Post.. etc where,
                       methods automatically fills the TIMESTAMP when a row was updated

  Note: After these you need to activate Auditing of Date. For which you need to add @EnableJpaAuditing in Configurations
----------------------------------------------------------------------------------------------------------------------------------------
  if you want your own Listener class, then you can define them
  There are annotations which is used to handle the  event
  @PrePersist -> So when our app does save() via Repository, if we want JPA can notify before inserting to DB telling a new row is going is to be inserted.
                 Now, if app wants, they can log this or do some action
  @PostPersist -> After inserting a row, JPA notifies
  @PreUpdate
  @PostUpdate
  @PreRemove
  @PostRemove
  @PostLoad -> After a row of a table is being read, JPA notifies and whichever method is annotated with @PostLoad handles the event
  These above are not possible in "AuditingEventListener.clas", as they are use to just automatically audit date time etc.
*/

public abstract class BaseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @CreatedDate
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updatedAt;

}
