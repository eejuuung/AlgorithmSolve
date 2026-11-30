WITH D_GRADE AS (
    SELECT 
        CASE
            WHEN (d.SKILL_CODE & (
                SELECT SUM(CODE)
                FROM SKILLCODES
                WHERE CATEGORY = 'Front End'
            )) > 0
            AND (d.SKILL_CODE & (
                SELECT SUM(CODE)
                FROM SKILLCODES
                WHERE NAME = 'Python'
            )) > 0 THEN 'A'
    
            WHEN (d.SKILL_CODE & (
                SELECT SUM(CODE)
                FROM SKILLCODES
                WHERE NAME = 'C#'
            )) > 0 THEN 'B'
    
            WHEN (d.SKILL_CODE & (
                SELECT SUM(CODE)
                FROM SKILLCODES
                WHERE CATEGORY = 'Front End'
            )) > 0 THEN 'C'
        END AS GRADE, D.ID, D.EMAIL
    FROM DEVELOPERS d
)

SELECT GRADE, ID, EMAIL
FROM D_GRADE
WHERE GRADE IS NOT NULL
ORDER BY GRADE, ID;