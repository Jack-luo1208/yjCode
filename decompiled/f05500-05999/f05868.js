function isDark(arg0) {
  let obj;
  let tmp7;
  let tmp8;
  let tmp9;
  try {
    obj = closure_1_2();
  } catch (e) {
    const defaultResult = obj.default(arg0);
    let tmp5;
    if (defaultResult != null) {
      const items = [, , , ];
      items[0] = defaultResult >>> 24;
      items[1] = defaultResult >>> 16 & 255;
      items[2] = defaultResult >>> 8 & 255;
      items[3] = defaultResult & 255;
      tmp5 = items;
    }
    if (tmp5) {
      [tmp7, tmp8, tmp9] = tmp5;
      return (tmp7 * 2126 + tmp8 * 7152 + tmp9 * 722) / 10000 < 128;
    }
  }
}
