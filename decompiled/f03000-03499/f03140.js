function prepareBitmap(arg0) {
  let str;
  let tmp;
  let tmp2;
  [tmp, str, tmp2] = arg0;
  const items = [, , ];
  items[0] = tmp;
  const parts = str.split(",");
  items[1] = parts.map(function() { /* body not rendered: F8038 */ });
  items[2] = Uint8Array.from(atob(tmp2), () => { /* body not rendered: F8039 */ });
  return items;
}
