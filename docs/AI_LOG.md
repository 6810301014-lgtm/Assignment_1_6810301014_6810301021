# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
|2026-11-21|6810301021-sittipat และ 6810301014-lgtm|ChatGPT|ช่วยจัดทำ/ปรับเอกสาร README.md และเพิ่มข้อความนโยบาย AI ขั้น R0 กับ checklist|ตรวจสอบเนื้อหาและรูปแบบ Markdown ในไฟล์ README.md ด้วยตนเองก่อนนำไปใช้ ไม่ได้ใช้ผลนี้เป็นหลักฐานว่าโค้ดหรือการทดสอบผ่าน|Kept (ใช้เป็นร่างเอกสารและตรวจแก้ต่อ)|
|2026-12-01|6810301021-sittipat และ 6810301014-lgtm|ChatGPT|ช่วยแนะนำการตรวจสอบและลบไฟล์ที่ไม่ต้องการ (Untracked files) ใน Git Repository โดยใช้คำสั่ง git clean|ตรวจสอบรายการไฟล์ด้วย git status และ git clean -n ก่อนลบ จากนั้นใช้ git clean -f และตรวจสอบผลลัพธ์อีกครั้งด้วย git status|Kept (ใช้คำแนะนำในการจัดการไฟล์ที่ไม่ต้องการ แต่ยังต้องตรวจสอบไฟล์ที่เหลือ)|
|2026-12-08|6810301021-sittipat และ 6810301014-lgtm|Claude (Sonnet 5.5)|Javadoc for Rating, Moviegoer, Movie, MovieCatalog and ReleasePolicy; reformatting of Movie.java (indent, line length, Javadoc position)|git diff --staged -w showed no logic change; ./mvnw -B verify green, 42 tests, 0 Checkstyle violations|kept all of it; rewrote nothing; ran the diff review before commit (082327f)|
|2026-12-09|6810301021-sittipat และ 6810301014-lgtm|none (instructor sample draft)|findByRating draft and 2 tests|4 tests from the Javadoc, 3 red on the draft; mutant caught; ./mvnw -B verify green|rejected the body and the null test; kept 1 test and the @see idea|
