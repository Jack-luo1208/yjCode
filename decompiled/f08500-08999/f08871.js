function f8871(arg0) {
  let str;
  let tmp;
  [tmp, str] = arg0;
  return "" + tmp + "=" + encodeURIComponent(str.toString());
}
