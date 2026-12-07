module.exports = function f738(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "nanoid", obj);
  const obj1 = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "customAlphabet", obj1);
  closure_0 = "useandom-26T198340PX75pxJACKVERYMINDBUSHWOLF_GQZbfghjklqvwyzrict";
  closure_1 = function customAlphabet() { /* body not rendered: F5569 */ };
  closure_2 = function nanoid() {

  let tmp4;
  let num = arg0;
  if (arg0 >= undefined) {
    num = 21;
  }
  let diff = tmp - 1;
  let str = "";
  let str2 = "";
  if (0 < (num | 0)) {
    do {
      let tmp3 = closure_0;
      let _Math = Math;
      str = `${closure_0[Math.random(Math) * 64 | 0]}`;
      tmp4 = diff;
      diff = diff - 1;
      str2 = str;
    } while (0 < tmp4);
  }
  return str2;

};
}
