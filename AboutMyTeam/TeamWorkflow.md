# Team Workflow — Lab#3 FizzBuzz TDD

## สมาชิกทีม

| ชื่อ | รหัส | Branch | ส่วนที่รับผิดชอบ | GitHub |
|---|---|---|---|---|
| Pakornkiat Srijan | 6733800452 | Pakornkiat_0045 | โครงเทส (JUnit jar + run_tests), เลขปกติ (1,2,4,7) | @pepe-beep |
| ปองภพ ศรีรักษ์ | 6733802797 | Phongphop_2797 | Readme/โฟลเดอร์, Fizz (÷3) | @phongphop279 |
| อชิรวัช บึงไสย์ | 6733802983 | Achirawat_2983 | TeamWorkflow, Buzz (÷5), FizzBuzz (÷15) | @DriedFishWaterMelon |

## กติกาการทำงานร่วมกัน

1. ทุกคนทำงานบน branch ของตัวเองเท่านั้น ห้าม commit ตรงบน main
2. หนึ่งวงจร TDD (เขียนเทส → ดูแดง → เขียนโค้ดให้ผ่าน → refactor → เขียว) = 1 commit + push
   ห้ามสะสมงานแล้ว push รวดเดียวท้าย
3. Merge เรียงคิวเข้า main และประกาศให้ทีมทราบก่อน merge ทุกครั้ง (การ merge ผิดพลาดอาจทับงานเพื่อน)
4. เกิด conflict ให้คน merge เป็นคนแก้ โดยมีเจ้าของโค้ดฝั่งอื่นนั่งดูยืนยัน (ตามหมายเหตุ worksheet)
5. รัน git status ก่อนทุก operation / commit message ต้องบอกให้ชัดว่าทำอะไร
6. ก่อนเริ่มเขียนโค้ดทุกครั้ง: git fetch origin แล้ว merge origin/main เข้า branch ตัวเองก่อน

## ลำดับการ merge เข้า main (ตามจริง)

แผนเดิม: Pakornkiat_0045 → Phongphop_2797 (Fizz) → Achirawat_2983 (Buzz/FizzBuzz)

ลำดับที่เกิดขึ้นจริง:

1. Pakornkiat_0045 — โครงเทส + เลขปกติ ✅
2. Achirawat_2983 — FizzBuzz (÷15) ✅ (merge ก่อนแผน)
3. Phongphop_2797 — Readme, AboutMyTeam, Fizz (÷3)
4. Achirawat_2983 — Buzz (÷5) + แก้ conflict กับ Fizz ใน FizzBuzz.java (merge ลำดับสุดท้าย)

ลำดับเงื่อนไขใน `fizzBuzz()` ต้องเช็ค `% 15` ก่อนเสมอ แล้วจึง `% 5` และ `% 3`
