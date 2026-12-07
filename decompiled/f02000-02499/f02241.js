function recursivelyTraverseDeletionEffects(arg0, arg1, arg2) {
  let sibling;
  try {
    sibling = arg2.child;
  } catch (e) {
    if (null < sibling) {
      do {
        let tmp5 = closure_1_308;
        let tmp6 = closure_1_308(arg0, arg1, sibling);
        sibling = sibling.sibling;
      } while (null < sibling);
    }
  }
}
