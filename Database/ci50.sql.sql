SET FOREIGN_KEY_CHECKS = 0; -- Turn off safety lock to allow cleanup

-- 1. WIPE OLD DATA (Start Fresh)
TRUNCATE TABLE `referendum_options`;
TRUNCATE TABLE `voter_history`;
TRUNCATE TABLE `referendum`;
TRUNCATE TABLE `voters`;
TRUNCATE TABLE `scc_code`;

-- 2. INSERT REFERENDUMS (Status is 'OPEN' by default for the demo)
INSERT INTO `referendum` (referendum_id, title, text, status) VALUES 
(1, 'Boundary Expansion', 'Should Shangri-La pursue an expansion of its administrative boundaries to incorporate adjacent counties?', 'OPEN'),
(2, 'Cigarette Ban', 'Should Shangri-La prohibit cigarette sales?', 'OPEN');

-- 3. INSERT OPTIONS (Exact text from PDF)
INSERT INTO `referendum_options` (referendum_id, option_text) VALUES 
(1,'Option 1 - Expand its boundaries to include all adjacent counties.'),
(1,'Option 2 - Remain status quo'),
(2,'Yes'),
(2,'No');

-- 4. INSERT VALID SCC CODES (For Registration)
INSERT INTO `scc_code` VALUES 
('0IXYCAH8UW',0),('12EOU5RGVX',0),('1AZN0FXJVM',0),('46HJV9KH1F',0),
('4XRDN9O4AW',0),('921664ML8D',0),('9IJKHGHJK4',0),('A546AKU16A',0),
('GKJ3K1YBGE',0),('IGBQET8OOY',0),('IKKSZYJTSH',0),('JOV50TOSYR',0),
('N5J53QK9FO',0),('R2ZHBUYO2V',0),('S6K3AV3IVR',0),('SDUBJ5IOYB',0),
('V0GB2G690L',0),('YFUVLYBQZR',0),('Z9HOC1LF4X',0),('ZDN06T01V9',0);

SET FOREIGN_KEY_CHECKS = 1; -- Turn safety lock back on