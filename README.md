# ooplab03-231126
นายสุกฤษฏิ์ วงค์อ๊อด 680610728<br>
1.มีตัวละครที่สามารถสวมใส่อาวุธได้ 2 แบบ คือ ดาบ และโล่ซึ่งสามารถสวมใส่ได้อย่างใดอย่างนึงโดยเมื่อสวมใส่จะได้รับสเตตัสเพิ่มโดยดาบได้พลังโจมตี และโล่ได้พลังป้องกัน<br>
2.ตัวละครมีเลเวล และมีสเตตัสคือ hp, atk, def, mana, spd ซึ่งถ้าเลเวลเพิ่มสเตตัสก็จะเพิ่ม<br>
3.ของสวมใส่คือดาบและโล่ซึ่งมี สเตตัสของมันเองและเพิ่มตามเลเวลของตัวเอง และเมื่อสวมใส่จะทำให้ spd ลดลง โดยเมื่อเลเวลเพิ่มก็จะทำให้ spd เพิ่มเช่นกัน โดยเฉพาะดาบเมื่อเลเวลเกิน 40 จะทำให้ spd เพิ่มจากเดิม<br>
4.ตัวแปรทั้งหมดเป็น instance variable โดยสเตตัสทั้งหมดเป็น private <br>
5.characterมีฟังก์ชัน คือ เลเวลอัพ สวมและปลดอาวุธ ดูสเตตัส พลังโจมตี และการรับแดเมจ<br>
6.อาวุธ มี เลเวลอัพ และคำนวณการลด spd<br>
7.สูตรคำนวณ<br>
Character<br>
- maxHp = 100 + (10 * level)<br>
- maxMana = 50 + (2 * level)<br>
- def = 10 + (1.2 * level)<br>
- atk = 15 + (1.5 * level)<br>
- maxSpd = baseSpeed * (0.1 + (0.03 * level))<br>
- atkdmg = atk + swordATK<br>
- maxDef = def + shieldDEF <br>
- recievedmg = hp - (opponentdmg - (defense + equippedShield.def))
Sword<br>
- dmg = baseDamage * (1 + (0.1 * level))<br>
- SwordSpd = baseRunSpeed * (0.1 + (0.03 * charlevel) - (0.08 - (0.002 * level)))<br>
Shield<br>
- def = baseDefense * (1 + (0.05 * level))<br>
- ShieldSpd = baseRunSpeed * (0.1 + (0.03 * charlevel) - (0.12 - (0.0015 * level)))<br>
