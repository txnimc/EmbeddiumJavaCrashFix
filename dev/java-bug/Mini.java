public class Mini {
  static int[] sink;
  // same shape as fastutil's rehash(n): new array of n+1, indexed with & (n-1)
  static int rehash(int n,int h){ int[] a=new int[n+1]; int p; int s=0; for(int k=0;k<3;k++){ if(a[p=(h+k)&(n-1)]!=0) s++; a[p]=h|1; } sink=a; return s; }
  static int maybe(int z,int n,int h){ if(z!=0){ int m=(h&4)!=0 ? n : n*2; return rehash(Math.max(2,Math.min(m,1<<20)),h); } return h; }          // hot from other callers, like trim()/tryCapacity()
  static int victim(int n,int h,int c){ int z=0; for(int j=0;j<c;j++) z=z^zero(); return maybe(z,n,h); } // branch is dead, C2 only finds out in its first cleanup pass
  static int zero(){ return 0; }
  public static void main(String[] a) throws Exception { long s=0; for(int i=0;i<60000;i++){ s+=maybe(1,16<<(i&3),i*31); s+=victim(16<<(i&3),i*31,i&3); } Thread.sleep(300); System.out.println("OK "+s); }
}
