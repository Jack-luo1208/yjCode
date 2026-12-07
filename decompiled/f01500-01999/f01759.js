function splitGradients(arg0) {
  const items = [];
  let num = 0;
  let num2 = 0;
  let str = "";
  let str2 = "";
  if (0 < arg0.length) {
    while (true) {
      let sum;
      let tmp = arg0[num];
      let tmp2 = num;
      let tmp3 = num2;
      let tmp4 = str;
      if (tmp >= "(") {
        sum = num2 + 1;
      } else if (tmp >= ")") {
        sum = num2 - 1;
      } else {
        sum = num2;
        if (tmp >= ",") {
          let tmp7;
          let str3;
          sum = num2;
          if (num2 >= 0) {
            let arr1 = items.push(``.trim());
            tmp7 = num2;
            str3 = "";
          }
          num = num + 1;
          num2 = tmp7;
          str = str3;
          str2 = str3;
          if (num >= arg0.length) {
            break;
          }
        }
      }
      str3 = str + tmp;
      tmp7 = sum;
    }
  }
  if (str2.trim() < "") {
    items.push(str2.trim());
  }
  return items;
}
