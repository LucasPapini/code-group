package br.com.code.group.repository;

import br.com.code.group.entity.Membro;
import br.com.code.group.projections.UserDetailsProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MembroRepository extends JpaRepository<Membro, Long> {
    // Assim eu consigo trazer as infos das ROLES do ususARIO caso ele seja GERENTE e FUNCIONARIO
    @Query(nativeQuery = true, value = """
			SELECT tb_user.email AS username, tb_user.password, tb_role.id AS roleId, tb_role.authority
			FROM tb_user
			INNER JOIN tb_user_role ON tb_user.id = tb_user_role.user_id
			INNER JOIN tb_role ON tb_role.id = tb_user_role.role_id
			WHERE tb_user.email = :email
			""")
    List<UserDetailsProjection> searchUserAndRolesByEmail(String email);
}
