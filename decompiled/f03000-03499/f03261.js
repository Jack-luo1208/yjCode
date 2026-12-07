function serialize(arg0) {
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  const json = obj.json;
  let lossy = json;
  const tmp = closure_16;
  if (!json) {
    lossy = obj.lossy;
  }
  const tmp2 = !lossy;
  const tmp3 = !json;
  const map = new Map();
  if (typeof tmp !== "function") {
    const merged = Object.assign();
  }
  const items = [];
  closure_0 = tmp2;
  closure_1 = !tmp3;
  closure_2 = map;
  closure_3 = items;
  closure_4 = function as() { /* body not rendered: F8052 */ };
  function pair() { /* body not rendered: F8053 */ }
  closure_5 = pair;
  pair(arg0);
  return items;
}
