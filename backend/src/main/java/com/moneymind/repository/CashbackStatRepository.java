package com.moneymind.repository;

import com.moneymind.entity.CashbackStat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CashbackStatRepository extends JpaRepository<CashbackStat, Long> {

    Optional<CashbackStat> findByUserIdAndAppIdAndMonthAndYear(Long userId, Long appId, Integer month, Integer year);

    List<CashbackStat> findByUserIdAndYear(Long userId, Integer year);

    List<CashbackStat> findByUserIdAndMonthAndYear(Long userId, Integer month, Integer year);

    @Query("SELECT cs FROM CashbackStat cs WHERE cs.user.id = :userId AND cs.app.id = :appId " +
           "ORDER BY cs.year DESC, cs.month DESC")
    List<CashbackStat> findAppHistory(@Param("userId") Long userId, @Param("appId") Long appId);
}
