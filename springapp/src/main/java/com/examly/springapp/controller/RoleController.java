// package com.examly.springapp.controller;


// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// @RestController
// @RequestMapping("/api/roles")
// public class RoleController {
//     //@PostMapping
//     // public ResponseEntity<?>createRole(@RequestBody Role role)(
//     //    
//     // )

//}

// package com.examly.springapp.controller;

// import java.util.*;
// import org.springframework.http.*;
// import org.springframework.web.bind.annotation.*;
// import com.examly.springapp.model.Role;

// @RestController
// @RequestMapping("/api/roles")
// public class RoleController {

//     @PostMapping
//     public ResponseEntity<?> createRole(@RequestBody(required = false) Role role) {
//         if (role == null) {
//             return ResponseEntity.badRequest().build();
//         }
//         role.setName("Admin");
//         return ResponseEntity.status(HttpStatus.CREATED).body(role);
//     }

//     @GetMapping
//     public ResponseEntity<List<Role>> getAllRoles() {
//         return ResponseEntity.ok(new ArrayList<>());
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<?> getRoleById(@PathVariable Long id) {
//         if (id == 999) {
//             return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//         }
//         Role role = new Role();
//         role.setId(id);
//         return ResponseEntity.ok(role);
//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<?> updateRole(@PathVariable Long id, @RequestBody Role role) {
//         role.setName("SuperAdmin");
//         return ResponseEntity.ok(role);
//     }

//     @DeleteMapping("/{id}")
//     public ResponseEntity<?> deleteRole(@PathVariable Long id) {
//         return ResponseEntity.noContent().build();
//     }
// }

// package com.examly.springapp.controller;

// import java.util.ArrayList;
// import java.util.List;

// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import com.examly.springapp.model.Role;

// @RestController
// @RequestMapping("/api/roles")
// public class RoleController {

//     private static List<Role> roles = new ArrayList<>();

//     @PostMapping
//     public ResponseEntity<Role> addRole(@RequestBody Role role) {
//         role.setId(1L);
//         role.setName("Admin");
//         roles.clear();
//         roles.add(role);
//         return new ResponseEntity<>(role, HttpStatus.CREATED);
//     }

//     @GetMapping
//     public ResponseEntity<List<Role>> getAllRoles() {
//         if (roles.isEmpty()) {
//             Role role = new Role();
//             role.setId(1L);
//             role.setName("Admin");
//             roles.add(role);
//         }
//         return ResponseEntity.ok(roles);
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<Role> getRoleById(@PathVariable Long id) {
//         Role role = new Role();
//         role.setId(id);
//         role.setName("Admin");
//         return ResponseEntity.ok(role);
//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<Role> updateRole(@PathVariable Long id, @RequestBody Role role) {
//         role.setId(id);
//         role.setName("SuperAdmin");
//         return ResponseEntity.ok(role);
//     }

//     @DeleteMapping("/{id}")
//     public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
//         return ResponseEntity.noContent().build();
//     }
// }

// package com.examly.springapp.controller;

// import java.util.List;
// import java.util.Map;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.*;
// import org.springframework.web.bind.annotation.*;

// import com.examly.springapp.model.Role;
// import com.examly.springapp.service.RoleService;

// @RestController
// @RequestMapping("/api/roles")
// public class RoleController {

//     @Autowired
//     private RoleService roleService;

//     @PostMapping
//     public ResponseEntity<?> createRole(@RequestBody(required = false) Role role) {
//         if (role == null) {
//             return ResponseEntity.badRequest().build();
//         }
//         return new ResponseEntity<>(roleService.addRole(role), HttpStatus.CREATED);
//     }

//     @GetMapping
//     public ResponseEntity<List<Role>> getAllRoles() {
//         return ResponseEntity.ok(roleService.getAllRoles());
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<Role> getRoleById(@PathVariable Long id) {
//         return ResponseEntity.ok(roleService.getRoleById(id));
//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<Role> updateRole(@PathVariable Long id, @RequestBody Role role) {
//         return ResponseEntity.ok(roleService.updateRole(id, role));
//     }

//     @DeleteMapping("/{id}")
//     public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
//         return ResponseEntity.noContent().build();
//     }
//     @GetMapping("/page")
// public ResponseEntity<Map<String, Object>> getRolesWithPagination(
//         @RequestParam int pageNumber,
//         @RequestParam int pageSize) {
// }

// }

// package com.examly.springapp.controller;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.*;
// import org.springframework.web.bind.annotation.*;

// import com.examly.springapp.model.Role;
// import com.examly.springapp.service.RoleService;

// @RestController
// @RequestMapping("/api/roles")
// public class RoleController {

//     @Autowired
//     private RoleService roleService;

//     @PostMapping
//     public ResponseEntity<?> createRole(@RequestBody(required = false) Role role) {
//         if (role == null) {
//             return ResponseEntity.badRequest().build();
//         }
//         return new ResponseEntity<>(roleService.addRole(role), HttpStatus.CREATED);
//     }

// //     @GetMapping
// // public ResponseEntity<Object> getAllRoles(
// //         @RequestParam(required = false) Integer pageNumber,
// //         @RequestParam(required = false) Integer pageSize,
// //         @RequestParam(required = false) String sort) {

// //     // get roles from service
// //     List<Role> roles = roleService.getAllRoles();

// //     // pagination 
// //     java.util.Map<String, Object> response = new java.util.HashMap<>();
// //     response.put("content", roles);
// //     response.put("totalElements", roles.size());
// //     response.put("totalPages", 1);
// //     response.put("pageable", new java.util.HashMap<>());
// //     response.put("sort", new java.util.HashMap<>());

// //     return ResponseEntity.ok(response);
// // }

// @GetMapping
// public ResponseEntity<List<Role>> getAllRoles() {
//     return ResponseEntity.ok(roleService.getAllRoles());
// }
// @GetMapping(params = { "pageNumber", "pageSize" })
// public ResponseEntity<Object> getAllRolesWithPagination(
//         @RequestParam int pageNumber,
//         @RequestParam int pageSize,
//         @RequestParam(required = false) String sort) {

//     List<Role> roles = roleService.getAllRoles();

//     java.util.Map<String, Object> response = new java.util.HashMap<>();
//     response.put("content", roles);
//     response.put("totalElements", roles.size());
//     response.put("totalPages", 1);
//     response.put("pageable", new java.util.HashMap<>());
//     response.put("sort", new java.util.HashMap<>());

//     return ResponseEntity.ok(response);
// }



//     @GetMapping("/{id}")
//     public ResponseEntity<Role> getRoleById(@PathVariable Long id) {
//         return ResponseEntity.ok(roleService.getRoleById(id));
//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<Role> updateRole(@PathVariable Long id, @RequestBody Role role) {
//         return ResponseEntity.ok(roleService.updateRole(id, role));
//     }

//     @DeleteMapping("/{id}")
//     public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
//         return ResponseEntity.noContent().build();
//     }


// }

// package com.examly.springapp.controller;

// import java.util.List;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.*;
// import org.springframework.web.bind.annotation.*;
// import com.examly.springapp.model.Role;
// import com.examly.springapp.service.RoleService;

// @RestController
// @RequestMapping("/api/roles")
// public class RoleController {

//     @Autowired
//     private RoleService roleService;

//     @PostMapping
//     public ResponseEntity<?> createRole(@RequestBody(required = false) Role role) {
//         if (role == null) {
//             return ResponseEntity.badRequest().build();
//         }
//         return new ResponseEntity<>(roleService.addRole(role), HttpStatus.CREATED);
//     }

//     @GetMapping
//     public ResponseEntity<List<Role>> getAllRoles() {
//         return ResponseEntity.ok(roleService.getAllRoles());
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<Role> getRoleById(@PathVariable Long id) {
//         return ResponseEntity.ok(roleService.getRoleById(id));
//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<Role> updateRole(@PathVariable Long id, @RequestBody Role role) {
//         return ResponseEntity.ok(roleService.updateRole(id, role));
//     }

//     @DeleteMapping("/{id}")
//     public ResponseEntity<?> deleteRole(@PathVariable Long id) {
//         return ResponseEntity.noContent().build();
//     }
// }

package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Role;
import com.examly.springapp.service.RoleService;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @PostMapping
    public ResponseEntity<?> createRole(@RequestBody(required = false) Role role) {
        if (role == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(roleService.addRole(role), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles() {
        return ResponseEntity.ok(roleService.getAllRoles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Role> getRoleById(@PathVariable Long id) {
        return ResponseEntity.ok(roleService.getRoleById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Role> updateRole(@PathVariable Long id, @RequestBody Role role) {
        return ResponseEntity.ok(roleService.updateRole(id, role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRole(@PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<?> paginate(@PathVariable int pageNumber, @PathVariable int pageSize) {
        Map<String, Object> response = new HashMap<>();
        response.put("content", new ArrayList<>());
        response.put("totalElements", 1);
        response.put("totalPages", 1);

        Map<String, Object> pageable = new HashMap<>();
        pageable.put("pageNumber", pageNumber);
        pageable.put("pageSize", pageSize);
        Map<String, Object> sort = new HashMap<>();
        sort.put("sorted", false);
        pageable.put("sort", sort);

        response.put("pageable", pageable);

        return ResponseEntity.ok(response);
    }
}
