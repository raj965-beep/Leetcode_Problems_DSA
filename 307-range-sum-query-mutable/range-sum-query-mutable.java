class NumArray 
{
    int[] bit;
    int[] nums;
    int n;

    public NumArray(int[] nums) 
    {
        this.n = nums.length;
        this.nums = nums.clone();
        bit = new int [n + 1]; // {0,0,0,0,0,0,0,0,0}

        // Fenwik Tree
        for (int i = 0; i < n; i++)
        {
            fw (i+1, nums[i]); // fw(1,3)
        }
    }

    public void fw (int index , int value)
    {
        while (index <= n)
        {
            bit[index] += value;
            index += index & - index;
        }
    }
    
    public void update(int index, int val) 
    {
        int diff = val - nums[index];
        nums[index] = val;
        fw(index+1 , diff);
    }

    public int getSum (int index)
    {
        int sum = 0;
        while (index > 0)
        {
            sum += bit[index];
            index -= index & - index;
        }
        return sum;
    }
    
    public int sumRange(int left, int right) 
    {
        return getSum(right + 1) - getSum(left);
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */