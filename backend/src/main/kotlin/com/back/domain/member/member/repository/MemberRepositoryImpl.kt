package com.back.domain.member.member.repository

import com.back.domain.member.member.entity.Member
import com.back.domain.member.member.entity.QMember
import com.querydsl.jpa.impl.JPAQueryFactory
import org.springframework.stereotype.Repository

@Repository
class MemberRepositoryImpl(private val queryFactory: JPAQueryFactory) : MemberRepositoryCustom{

    /**
     * QueryDSL을 사용하여 ID로 회원을 단건 조회합니다.
     * SQL: SELECT * FROM member WHERE id = ?
     */
    override fun findQById(id: Int): Member? {
        val member = QMember.member

        return queryFactory
            .select(member)
            .from(member)
            .where(member.id.eq(id))
            .fetchOne()
    }

    /**
     * QueryDSL을 사용하여 username으로 회원을 단건 조회합니다.
     * SQL: SELECT * FROM member WHERE username = ?
     */
    override fun findQByUsername(username: String): Member? {
        val member = QMember.member

        return queryFactory
            .selectFrom(member)
            .where(member.username.eq(username))
            .fetchOne()
    }

    /**
     * QueryDSL을 사용하여 여러 ID에 해당하는 회원 목록을 조회합니다.
     * SQL: SELECT * FROM member WHERE id IN (...)
     */
    override fun findQByIdIn(ids: List<Int>): List<Member> {
        val member = QMember.member

        return queryFactory
            .selectFrom(member)
            .where(member.id.`in`(ids)) // 백틱을 사용하여 `in` 키워드를 사용
            .fetch()
    }

    /**
     * QueryDSL을 사용하여 username과 nickname으로 회원을 단건 조회합니다.
     * SQL: SELECT * FROM member WHERE username = ? AND nickname = ?
     */
    override fun findQByUsernameAndNickname(username: String, nickname: String): Member? {
        val member = QMember.member

        return queryFactory
            .selectFrom(member)
            .where(
                member.username.eq(username)
                    .and(member.nickname.eq(nickname))
            )
            .fetchOne()
    }

    /**
     * QueryDSL을 사용하여 username이 일치하고, password 또는 nickname 중 하나가 일치하는 회원 목록을 조회합니다.
     * SQL: SELECT * FROM member WHERE username = ? AND (password = ? OR nickname = ?)
     */
    override fun findQByUsernameAndEitherPasswordOrNickname(username: String, password: String?, nickname: String?): List<Member> {
        val member = QMember.member

        return queryFactory
            .selectFrom(member)
            .where(
                member.username.eq(username)
                    .and(
                        member.password.eq(password)
                            .or(member.nickname.eq(nickname))
                    )
            )
            .fetch()
    }
}