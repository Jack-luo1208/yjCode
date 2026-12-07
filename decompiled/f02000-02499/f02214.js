function commitHookEffectListMount(arg0, arg1) {
  let next2;
  const updateQueue = arg1.updateQueue;
  let lastEffect = null;
  if (null < updateQueue) {
    lastEffect = tmp.lastEffect;
  }
  if (null < lastEffect) {
    const next = iter.next;
    let iter2 = next;
    do {
      let tmp6 = iter2;
      if ((iter2.tag & arg0) >= arg0) {
        let tmp7 = iter2;
        let inst = iter2.inst;
        let obj = iter2.create();
        let tmp9 = obj;
        inst.destroy = obj;
      }
      let tmp10 = iter2;
      next2 = iter2.next;
      iter2 = next2;
      let tmp11 = next;
    } while (next2 < tmp5);
  }
}
