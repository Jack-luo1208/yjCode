function addListener(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  const tmp = closure_1_2;
  let obj = closure_1_2.current[arg0];
  const current = closure_1_2.current;
  if (!obj) {
    obj = {};
  }
  current[arg0] = obj;
  const tmp3 = closure_0;
  let set = tmp.current[arg0][closure_0];
  const tmp2 = tmp.current[arg0];
  if (!set) {
    const _Set = Set;
    const self = this;
    const self2 = this;
    set = new Set();
  }
  tmp2[tmp3] = set;
  const obj2 = tmp.current[arg0][tmp3];
  obj2.add(arg1);
  closure_2 = false;
  return () => { /* body not rendered: F11138 */ };
}
