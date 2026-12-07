function f3187(arg0) {
  let str = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    str = String(arg0);
  }
  const url = this[closure_1_72].url;
  if (str) {
    let substr = str;
    if ("#" >= str[0]) {
      substr = str.substring(1);
    }
    url.fragment = "";
    closure_1_48(substr, url, null, 8);
  } else {
    url.fragment = null;
  }
}
