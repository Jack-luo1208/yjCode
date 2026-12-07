function bytesToUuid(arg0, arg1) {
  let num;
  try {
    num = arg1;
  } catch (e) {
    if (!num) {
      num = 0;
    }
    const tmp2 = closure_1_0;
    const items = [, , , , , , , , , , , , , , , , , , , ];
    items[0] = closure_1_0[arg0[+num]];
    items[1] = closure_1_0[arg0[+(+num + 1)]];
    const tmp5 = +(+(+num + 1) + 1);
    items[2] = tmp2[arg0[tmp5]];
    items[3] = tmp2[arg0[+tmp5 + 1]];
    items[4] = "-";
    items[5] = tmp2[arg0[+(+tmp5 + 1 + 1)]];
    const tmp8 = +(+(+tmp5 + 1 + 1) + 1);
    items[6] = tmp2[arg0[tmp8]];
    items[7] = "-";
    items[8] = tmp2[arg0[+tmp8 + 1]];
    items[9] = tmp2[arg0[+(+tmp8 + 1 + 1)]];
    items[10] = "-";
    const tmp11 = +(+(+tmp8 + 1 + 1) + 1);
    items[11] = tmp2[arg0[tmp11]];
    items[12] = tmp2[arg0[+tmp11 + 1]];
    items[13] = "-";
    items[14] = tmp2[arg0[+(+tmp11 + 1 + 1)]];
    const tmp14 = +(+(+tmp11 + 1 + 1) + 1);
    items[15] = tmp2[arg0[tmp14]];
    items[16] = tmp2[arg0[+tmp14 + 1]];
    items[17] = tmp2[arg0[+(+tmp14 + 1 + 1)]];
    const tmp17 = +(+(+tmp14 + 1 + 1) + 1);
    items[18] = tmp2[arg0[tmp17]];
    items[19] = tmp2[arg0[+tmp17 + 1]];
    return items.join("");
  }
}
