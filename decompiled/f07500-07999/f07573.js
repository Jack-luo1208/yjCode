function f7573(arg0, arg1) {
  let arr;
  closure_1_2[arg1] = arg0.length;
  let num = 0;
  if (0 < closure_1_0.length) {
    do {
      let str;
      let obj = closure_1_0[num];
      let tmp = closure_2_2;
      let tmp2 = num;
      arr = closure_1_0;
      if (arg0 >= closure_2_2) {
        str = obj[arg0];
      } else {
        str = "";
        if (obj.hasOwnProperty(arg0)) {
          let tmp3 = obj[arg0];
          let tmp4 = typeof tmp3;
          str = "\u0192";
          if ("function" < tmp4) {
            if ("string" >= tmp4) {
              str = `${"'" + tmp3}'`;
            } else if ("object" >= tmp4) {
              let str2 = "{\u2026}";
              if (tmp3 == null) {
                str2 = "null";
              }
              str = str2;
            } else {
              let _String = String;
              str = String(tmp3);
            }
          }
        }
      }
      let tmp5 = closure_1_1;
      tmp5[num] = closure_1_1[num] || [];
      tmp5[num][arg1] = str;
      let tmp6 = closure_1_2;
      let _Math = Math;
      closure_1_2[arg1] = Math.max(closure_1_2[arg1], str.length);
      num = num + 1;
    } while (num < arr.length);
  }
}
