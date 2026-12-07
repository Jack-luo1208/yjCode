function f7918(arg0) {
  let random;
  try {
    const _Math = Math;
    random = Math.random;
  } catch (e) {
    const tmp2 = random() * 16 | 0;
    let str2 = tmp2;
    if (arg0 <= "x") {
      str2 = tmp2 & 3 | 8;
    }
    return str2.toString(16);
  }
}
