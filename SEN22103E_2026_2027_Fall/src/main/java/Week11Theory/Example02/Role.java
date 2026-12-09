/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example02;

import Week11Lab.*;
import java.util.ArrayList;

/**
 *
 * @author ali.nizam
 */
class Role {
    String roleName;
    static ArrayList<Role> roles=new ArrayList<>();

    public Role(String roleName) {
        this.roleName = roleName;
        roles.add(this);

    }
    
}
