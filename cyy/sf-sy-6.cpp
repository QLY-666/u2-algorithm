#include <stdio.h>
#include <stdlib.h>
#include <string.h>

typedef struct {
    int id;      
    int start;   
    int finish;  
} Activity;

//按结束时间升序排列（用于最优策略）
int finishtime(const void *a,const void *b) 
{
 Activity *act_a = (Activity *)a;
 Activity *act_b = (Activity *)b;
 return act_a->finish - act_b->finish;
}

//按开始时间升序排列（用于对比策略）
int starttime(const void *a,const void *b) 
{
 Activity *act_a = (Activity *)a;
 Activity *act_b = (Activity *)b;
 return act_a->start - act_b->start;
}

//按结束时间排序（最优策略）
int greedyByFinish(Activity *acts, int n, int *result) 
{
 qsort(acts, n, sizeof(Activity),finishtime);
 int count = 0;
 int lastFinish = 0;
 for (int i = 0; i < n; i++) 
 {
  if (acts[i].start >= lastFinish) 
  {
   result[count++] = acts[i].id;
   lastFinish = acts[i].finish;
  }
 }
 return count;
}

//按开始时间排序（非最优策略）
int greedyByStart(Activity *acts, int n, int *result) 
{
 qsort(acts, n, sizeof(Activity),starttime);
 int count = 0;
 int lastFinish = 0;
 for (int i = 0; i < n; i++) 
 {
  if (acts[i].start >= lastFinish) 
  {
   result[count++] = acts[i].id;
   lastFinish = acts[i].finish;
  }
 }
 return count;
}

void printResult(int *result, int count) 
{
 for (int i = 0; i < count; i++) 
 {
  printf("%d ", result[i]);
 }
 printf("\n");
}

int main() 
{
 Activity acts[] = {
        {1, 1, 4}, {2, 3, 5}, {3, 0, 6}, {4, 5, 7}, {5, 3, 9},
        {6, 5, 9}, {7, 6, 10}, {8, 8, 11}, {9, 8, 12}, {10, 2, 14},
        {11, 12, 16}, {12, 13, 15}, {13, 14, 17}, {14, 15, 18}, {15, 16, 19},
        {16, 17, 20}, {17, 18, 21}, {18, 19, 22}, {19, 20, 23}, {20, 21, 24}
 };
 int n = 20;
 int result1[20], result2[20];
 
 printf("=== 贪心策略1：按结束时间排序（最优） ===\n");
 int count1 = greedyByFinish(acts, n, result1);
 printf("最多可安排活动数: %d\n", count1);
 printf("安排的活动编号: ");
 printResult(result1, count1);
  
 printf("\n=== 贪心策略2：按开始时间排序（非最优） ===\n");
 int count2 = greedyByStart(acts, n, result2);
 printf("最多可安排活动数: %d\n", count2);
 printf("安排的活动编号: ");
 printResult(result2, count2);
    
 printf("\n=== 比较结果 ===\n");
 printf("按结束时间排序选择: %d 个活动\n", count1);
 printf("按开始时间排序选择: %d 个活动\n", count2);
 printf("最优策略: 按结束时间排序\n");
 return 0;
}