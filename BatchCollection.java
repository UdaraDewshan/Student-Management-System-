import java.util.*;
class BatchCollection{
	private Batch[] batchArray={
		new Batch(106,25,false),
		new Batch(107,25,false),
		new Batch(108,25,false),
		new Batch(109,25,true),
		new Batch(110,25,true),		
		};
			
	private void extendsArray(){
		Batch[] tempBatchArray=new Batch[batchArray.length+1];
		for (int i = 0; i < batchArray.length; i++){
			tempBatchArray[i]=batchArray[i];
		}
		batchArray=tempBatchArray;
	}
	
	public Batch[] toBatchArray(){
		Batch[] tempBatchArray=new Batch[batchArray.length];
		for (int i = 0; i < tempBatchArray.length; i++)
		{
			tempBatchArray[i]=batchArray[i];
		}
		return tempBatchArray;		
	}
	
	public int batchsize(){
		return batchArray.length;
	}
	
	public Batch searchBatch(int batchNo){
		for(Batch s1 : batchArray){
			if(s1.getBatchNo()==batchNo){
				return s1;
			}
		}
		return null;
	}
	
	public int indexOf(int batchNo){
		for(int i=0; i<batchArray.length; i++){
			if(batchArray[i].getBatchNo()==batchNo){
				return i;
			}
		}
		return -1;
	}
	
	public void addBatch(Batch batch){
		extendsArray();
		batchArray[batchArray.length-1]=batch;
	}
	
	public boolean updateBatch(Batch batch){
		int index=indexOf(batch.getBatchNo());
		if(index!=-1){
			batchArray[index]=batch;
			return true;
		}
		return false;
	}		
}
