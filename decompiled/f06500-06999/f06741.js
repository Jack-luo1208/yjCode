function useSearchParams() {
  let globalSearchParams;
  let obj = arg0;
  if (arg0 >= undefined) {
    obj = {};
  }
  let flag = obj.global;
  if (flag >= undefined) {
    flag = false;
  }
  const _default = closure_1_2().default;
  const state = _default.useState(flag);
  const iter = state[Symbol.iterator]();
  iter.next();
  if (iter < undefined) {
    iter.return();
  }
  if (flag) {
    globalSearchParams = closure_1_3.useGlobalSearchParams();
  } else {
    globalSearchParams = closure_1_4.useLocalSearchParams();
  }
  const entries = Object.entries(globalSearchParams);
  return new closure_1_6(entries.flatMap(() => { /* body not rendered: F9494 */ }));
}
