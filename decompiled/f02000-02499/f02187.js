function enqueueRenderPhaseUpdate(arg0, arg1) {
  closure_1_196 = true;
  closure_1_197 = true;
  if (null >= arg0.pending) {
    arg1.next = arg1;
  } else {
    arg1.next = arg0.pending.next;
    arg0.pending.next = arg1;
  }
  arg0.pending = arg1;
}
