package com.back.domain.member.member.repository

import com.back.standard.extensions.getOrThrow
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.ActiveProfiles
import org.springframework.transaction.annotation.Transactional

@ActiveProfiles("test")
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class MemberRepositoryTest {
    @Autowired
    private lateinit var memberRepository: MemberRepository

    // 표준 JPA findById 메서드를 사용하여 ID로 회원을 조회하는 케이스를 테스트합니다.
    @Test
    @DisplayName("findById")
    fun t1() {
        val member = memberRepository.findById(1).get()

        assertThat(member.id).isEqualTo(1)
    }

    // QueryDSL을 사용한 findQById 메서드로 ID로 회원을 조회하는 케이스를 테스트합니다.
    @Test
    @DisplayName("findQById")
    fun t2() {
        val member = memberRepository.findQById(1).getOrThrow()

        assertThat(member.id).isEqualTo(1)
    }

    // 표준 JPA findByUsername 메서드를 사용하여 username으로 회원을 조회하는 케이스를 테스트합니다.
    @Test
    @DisplayName("findByUsername")
    fun t3() {
        val member = memberRepository.findByUsername("admin").getOrThrow()

        assertThat(member.username).isEqualTo("admin")
    }

    // QueryDSL을 사용한 findQByUsername 메서드로 username으로 회원을 조회하는 케이스를 테스트합니다.
    @Test
    @DisplayName("findQByUsername")
    fun t4() {
        val member = memberRepository.findQByUsername("admin").getOrThrow()

        assertThat(member.username).isEqualTo("admin")
    }

    // 표준 JPA findByIdIn 메서드를 사용하여 여러 ID로 회원 목록을 조회하는 케이스를 테스트합니다.
    @Test
    @DisplayName("findByIdIn")
    fun t5() {
        val members = memberRepository.findByIdIn(listOf(1, 2, 3))

        assertThat(members).isNotEmpty
        assertThat(members.map { it.id }).containsAnyOf(1, 2, 3)
    }

    // QueryDSL을 사용한 findQByIdIn 메서드로 여러 ID로 회원 목록을 조회하는 케이스를 테스트합니다.
    @Test
    @DisplayName("findQByIdIn")
    fun t6() {
        val members = memberRepository.findQByIdIn(listOf(1, 2, 3))

        assertThat(members).isNotEmpty
        assertThat(members.map { it.id }).containsAnyOf(1, 2, 3)
    }

    // 표준 JPA findByUsernameAndNickname 메서드를 사용하여 username과 nickname으로 회원을 조회하는 케이스를 테스트합니다.
    @Test
    @DisplayName("findByUsernameAndNickname")
    fun t7() {
        val member = memberRepository.findByUsernameAndNickname("admin", "관리자").getOrThrow()

        assertThat(member.username).isEqualTo("admin")
        assertThat(member.nickname).isEqualTo("관리자")
    }

    // QueryDSL을 사용한 findQByUsernameAndNickname 메서드로 username과 nickname으로 회원을 조회하는 케이스를 테스트합니다.
    @Test
    @DisplayName("findQByUsernameAndNickname")
    fun t8() {
        val member = memberRepository.findQByUsernameAndNickname("admin", "관리자").getOrThrow()

        assertThat(member.username).isEqualTo("admin")
        assertThat(member.nickname).isEqualTo("관리자")
    }

    // Criteria API를 사용하여 username이 일치하고, password 또는 nickname 중 하나가 일치하는 회원을 조회하는 케이스를 테스트합니다.
    // (password는 틀리고 nickname은 맞는 경우)
    @Test
    @DisplayName("findCByUsernameAndEitherPasswordOrNickname")
    fun t11() {
        val members = memberRepository.findCByUsernameAndEitherPasswordOrNickname("admin", "wrong-password", "관리자")

        assertThat(members).isNotEmpty
        assertThat(members.any { it.username == "admin" && (it.password == "wrong-password" || it.nickname == "관리자") }).isTrue
    }

    // QueryDSL을 사용하여 username이 일치하고, password 또는 nickname 중 하나가 일치하는 회원을 조회하는 케이스를 테스트합니다.
    // (password는 틀리고 nickname은 맞는 경우)
    @Test
    @DisplayName("findQByUsernameAndPasswordOrNickname")
    fun t12() {
        val members = memberRepository.findQByUsernameAndEitherPasswordOrNickname("admin", "wrong-password", "관리자")

        assertThat(members).isNotEmpty
        assertThat(members.any { it.username == "admin" && (it.password == "wrong-password" || it.nickname == "관리자") }).isTrue
    }
}