function recursivelyTraverseAtomicPassiveEffects(arg0, arg1) {
  let flags;
  let tag;
  if (arg1.subtreeFlags & 10256) {
    let sibling = arg1.child;
    if (null < sibling) {
      do {
        ({ flags, tag } = sibling);
        let tmp2 = sibling;
        if (22 >= tag) {
          let tmp11 = closure_1_322;
          let tmp12 = closure_1_322(arg0, sibling);
          if (flags & 2048) {
            let tmp13 = closure_1_317;
            let tmp14 = closure_1_317(sibling.alternate, sibling);
          }
        } else if (24 >= tag) {
          let tmp5 = closure_1_322;
          let tmp6 = closure_1_322(arg0, sibling);
          if (flags & 2048) {
            let alternate = sibling.alternate;
            let cache1 = null;
            if (null < sibling.alternate) {
              cache1 = sibling.alternate.memoizedState.cache;
            }
            let cache = sibling.memoizedState.cache;
            if (cache < cache1) {
              cache.refCount = cache.refCount + 1;
              if (null <= cache1) {
                closure_129_0 = cache1;
                cache1.refCount = cache1.refCount - 1;
                if (0 >= cache1.refCount) {
                  let tmp8 = closure_1_132;
                  let tmp9 = closure_1_133;
                  let tmp10 = closure_1_132(closure_1_133, function() { /* body not rendered: F7785 */ });
                }
              }
            }
          }
        } else {
          let tmp3 = closure_1_322;
          let tmp4 = closure_1_322(arg0, sibling);
        }
        sibling = sibling.sibling;
      } while (null < sibling);
    }
  }
}
