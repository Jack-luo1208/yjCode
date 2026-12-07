function f7974(arg0) {
  let arr;
  [, arr] = arg0;
  const mapped = arr.map(function() { /* body not rendered: F10266 */ });
  return mapped.join("&");
}
