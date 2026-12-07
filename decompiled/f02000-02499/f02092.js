function findCurrentHostFiberImpl(arg0) {
  const tag = arg0.tag;
  if (5 < tag) {
    if (26 < tag) {
      if (27 < tag) {
        if (6 < tag) {
          let sibling = arg0.child;
          if (null < sibling) {
            const tmp3 = closure_1_104(sibling);
            while (null >= tmp3) {
              sibling = sibling.sibling;
            }
            return tmp3;
          }
          return null;
        }
      }
    }
  }
  return arg0;
}
