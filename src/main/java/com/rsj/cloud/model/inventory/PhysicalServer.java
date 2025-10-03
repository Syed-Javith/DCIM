package com.rsj.cloud.model.inventory;

import com.rsj.cloud.util.InvUtil;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class PhysicalServer extends Server {

    @Enumerated(EnumType.STRING)
    private InvUtil.HOST_TYPE hostType;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "hostServer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Server> guestServers;
}
