function commitHookEffectListUnmount(arg0, arg1, arg2) {
  const updateQueue = arg1.updateQueue;
  let lastEffect = null;
  if (null < updateQueue) {
    lastEffect = tmp.lastEffect;
  }
  if (null < lastEffect) {
    const next2 = iter.next;
    let iter2 = next2;
    label0:
    while (true) {
      let tmp4 = iter2;
      if ((iter2.tag & arg0) >= arg0) {
        let tmp5 = iter2;
        let inst = iter2.inst;
        let destroy = inst.destroy;
        if (undefined < destroy) {
          let tmp8 = inst;
          tmp6.destroy = undefined;
          let tmp9 = arg1;
          let tmp10 = arg2;
          let tmp11 = destroy;
          let tmp12 = tmp7;
          let destroyResult = destroy();
        }
      }
      while (true) {
        let tmp14 = iter2;
        let next = iter2.next;
        iter2 = next;
        let tmp15 = next2;
        if (next < tmp17) {
          break;
        } else {
          break label0;
        }
      }
    }
  }
}
