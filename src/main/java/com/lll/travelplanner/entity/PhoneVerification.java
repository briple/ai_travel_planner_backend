package com.lll.travelplanner.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UpdateTimestamp;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.OffsetDateTime;

/**
 * @author Liululin
 * @date 2025/7/4 - 15:13
 */

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "phone_verification",
        indexes = @Index(name = "verification_phone_index", columnList = "phone")
)
public class PhoneVerification {
    @Id
    @GeneratedValue
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(unique = true)
    @Size(max = 64)
    @NotNull
    private String phone;

    @Column(length = 64)
    @Size(max = 64)
    @NotNull
    private String code;

    @UpdateTimestamp
    private OffsetDateTime codeTime;


}
