function commitDeletionEffectsOnFiber(arg0, arg1, arg2) {
  const obj = closure_1_92;
  if (obj) {
    if (typeof obj.onCommitFiberUnmount === "function") {
      obj.onCommitFiberUnmount(closure_1_91, arg2);
    }
  }
}
